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

// [START pubsub_v1_subscriber_modify_ack_deadline]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.pubsub.v1.SubscriptionAdminClient;
import com.google.pubsub.v1.ProjectSubscriptionName;
import java.io.IOException;
import java.util.Collections;

public class ModifyAckDeadline {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String subscriptionId = "example-subscription_id";
    String ackId = "example-ack_id";
    modifyAckDeadline(projectId, subscriptionId, ackId);
  }

  public static void modifyAckDeadline(String projectId, String subscriptionId, String ackId)
      throws Exception {
    try (SubscriptionAdminClient client = SubscriptionAdminClient.create()) {
      int ackDeadlineSeconds = 60;
      String subscription = ProjectSubscriptionName.format(projectId, subscriptionId);

      // Extend the processing time window before the message is redelivered.
      client.modifyAckDeadline(subscription, Collections.singletonList(ackId), ackDeadlineSeconds);
      System.out.println("Modified acknowledgment deadline for message: " + ackId);
    } catch (ApiException e) {
      System.err.println(
          "Error: ModifyAckDeadline request failed for subscription "
              + subscriptionId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END pubsub_v1_subscriber_modify_ack_deadline]