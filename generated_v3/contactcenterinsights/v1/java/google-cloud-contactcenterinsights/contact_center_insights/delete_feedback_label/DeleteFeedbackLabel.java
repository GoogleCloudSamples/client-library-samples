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

package com.google.cloud.contactcenterinsights.v1;

// [START contactcenterinsights_v1_contactcenterinsights_feedbacklabel_delete]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.FeedbackLabelName;

public class DeleteFeedbackLabel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String conversationId = "example-conversation_id";
    String feedbackLabelId = "example-feedback_label_id";
    deleteFeedbackLabel(projectId, locationId, conversationId, feedbackLabelId);
  }

  public static void deleteFeedbackLabel(
      String projectId, String locationId, String conversationId, String feedbackLabelId)
      throws Exception {
    // Initialize client that will be used to send requests.
    // Client instances can be reused and must be closed after use.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String name =
          FeedbackLabelName.of(projectId, locationId, conversationId, feedbackLabelId).toString();

      client.deleteFeedbackLabel(name);
      System.out.println("Deleted feedback label: " + name);
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_feedbacklabel_delete]