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

package com.google.cloud.pubsub.v1;

// [START pubsub_v1_publisher_topic_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.pubsub.v1.TopicAdminClient;
import com.google.protobuf.FieldMask;
import com.google.pubsub.v1.Topic;
import com.google.pubsub.v1.TopicName;
import java.io.IOException;

public class UpdateTopic {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String topicId = "example-topic-id";
    updateTopic(projectId, topicId);
  }

  public static void updateTopic(String projectId, String topicId) throws Exception {
    try (TopicAdminClient client = TopicAdminClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();
      Topic topic =
          Topic.newBuilder()
              .setName(TopicName.of(projectId, topicId).toString())
              .putLabels("environment", "dev")
              .build();

      Topic updatedTopic = client.updateTopic(topic, updateMask);
      System.out.println("Updated topic: " + updatedTopic.getName());
      System.out.println("Updated labels: " + updatedTopic.getLabelsMap());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateTopic request failed for topic "
              + topicId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create TopicAdminClient: " + e.getMessage());
    }
  }
}
// [END pubsub_v1_publisher_topic_update]