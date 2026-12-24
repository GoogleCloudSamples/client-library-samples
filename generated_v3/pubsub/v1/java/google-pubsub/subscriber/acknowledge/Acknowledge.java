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

// [START pubsub_v1_subscriber_acknowledge]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.pubsub.v1.SubscriptionAdminClient;
import com.google.pubsub.v1.ProjectSubscriptionName;
import java.io.IOException;
import java.util.Collections;

public class Acknowledge {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String subscriptionId = "example-subscription_id";
    String ackIds = "example-ack_ids";
    acknowledge(projectId, subscriptionId, ackIds);
  }

  public static void acknowledge(String projectId, String subscriptionId, String ackIds)
      throws Exception {
    try (SubscriptionAdminClient client = SubscriptionAdminClient.create()) {
      String subscription = ProjectSubscriptionName.format(projectId, subscriptionId);
      client.acknowledge(subscription, Collections.singletonList(ackIds));
      System.out.println("Acknowledged message successfully: " + ackIds);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: Acknowledge request failed for subscription "
              + subscriptionId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END pubsub_v1_subscriber_acknowledge]