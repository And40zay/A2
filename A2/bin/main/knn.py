import csv
import math


def classify_knn(training_file, testing_file, k):
    # Read CSV without header
    def read_csv(heart_csv):
        with open(heart_csv, "r", newline="", encoding="utf-8") as f:
            reader = csv.reader(f)
            return list(reader)

    # Nominal Euclidean distance
    def nominal_euclidean_distance(row1, row2):
        distance_sum = 0
        # exclude last column (class)
        for i in range(len(row1)):
            if row1[i] != row2[i]:
                distance_sum += 1
        return math.sqrt(distance_sum)

    training_data = read_csv(training_file)
    testing_data = read_csv(testing_file)

    predictions = []

    for test_row in testing_data:
        distances = []

        for train_index, train_row in enumerate(training_data):
            dist = nominal_euclidean_distance(test_row, train_row)

            # (distance, index, class)
            distances.append((dist, train_index, train_row[-1]))

        # sort by distance, then row index
        distances.sort(key=lambda x: (x[0], x[1]))

        k_neighbours = distances[:k]

        died_count = 0
        survived_count = 0

        for _, _, cls in k_neighbours:
            if cls == "died":
                died_count += 1
            else:
                survived_count += 1

        # voting tie → died
        if died_count >= survived_count:
            predictions.append("died")
        else:
            predictions.append("survived")

    return predictions


if __name__ == "__main__":
    training_file = "/Users/jake/Desktop/AI-AI/A2/heart.csv"
    testing_file = "/Users/jake/Desktop/AI-AI/A2/test_data.csv"

    # k = sqrt(number of training samples)
    with open(training_file, "r", newline="", encoding="utf-8") as f:
        reader = csv.reader(f)
        training_count = sum(1 for _ in reader)

    k = int(math.sqrt(training_count))

    results = classify_knn(training_file, testing_file, k)

    print(f"=== KNN Classification Results (k={k}) ===")
    for i, prediction in enumerate(results):
        print(f"Test_data{i + 1}: {prediction}")