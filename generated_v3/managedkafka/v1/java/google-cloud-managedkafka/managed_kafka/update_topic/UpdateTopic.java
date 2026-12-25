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

// [START managedkafka_v1_managedkafka_topic_update]
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import com.google.cloud.managedkafka.v1.Topic;
import com.google.cloud.managedkafka.v1.TopicName;
import com.google.protobuf.FieldMask;

public class UpdateTopic {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String topicId = "example-topic-id";
    updateTopic(projectId, locationId, clusterId, topicId);
  }

  public static void updateTopic(
      String projectId, String locationId, String clusterId, String topicId) throws Exception {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("configs").build();
      Topic topic =
          Topic.newBuilder()
              .setName(TopicName.of(projectId, locationId, clusterId, topicId).toString())
              .putConfigs("cleanup.policy", "compact")
              .build();

      Topic response = client.updateTopic(topic, updateMask);
      System.out.println("Updated topic: " + response.getName());
      System.out.println("Topic configs: " + response.getConfigsMap());
    }
  }
}
// [END managedkafka_v1_managedkafka_topic_update]