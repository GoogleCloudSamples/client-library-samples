// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.managedkafka.v1;

// [START managedkafka_v1_managedkafka_topic_create]
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import com.google.cloud.managedkafka.v1.Topic;

public class CreateTopic {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String topicId = "example-topic_id";
    createTopic(projectId, locationId, clusterId, topicId);
  }

  public static void createTopic(
      String projectId, String locationId, String clusterId, String topicId) throws Exception {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);
      Topic topic =
          Topic.newBuilder()
              .setPartitionCount(3)
              .setReplicationFactor(3)
              .build();

      Topic response = client.createTopic(parent, topic, topicId);
      System.out.printf("Created topic: %s%n", response.getName());
    }
  }
}
// [END managedkafka_v1_managedkafka_topic_create]