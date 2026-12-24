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

// [START contactcenterinsights_v1_contactcenterinsights_feedbacklabel_create]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ConversationName;
import com.google.cloud.contactcenterinsights.v1.CreateFeedbackLabelRequest;
import com.google.cloud.contactcenterinsights.v1.FeedbackLabel;
import com.google.cloud.contactcenterinsights.v1.QaAnswer;
import com.google.cloud.contactcenterinsights.v1.QaQuestionName;
import java.io.IOException;

public class CreateFeedbackLabel {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String conversationId = "example-conversation-id";
    String feedbackLabelId = "example-feedback-label-id";
    String qaScorecardId = "example-qa-scorecard-id";
    String qaScorecardRevisionId = "example-qa-revision-id";
    String qaQuestionId = "example-qa-question-id";
    createFeedbackLabel(
        projectId,
        locationId,
        conversationId,
        feedbackLabelId,
        qaScorecardId,
        qaScorecardRevisionId,
        qaQuestionId);
  }

  public static void createFeedbackLabel(
      String projectId,
      String locationId,
      String conversationId,
      String feedbackLabelId,
      String qaScorecardId,
      String qaScorecardRevisionId,
      String qaQuestionId)
      throws IOException {
    // Initialize the client.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String parent = ConversationName.of(projectId, locationId, conversationId).toString();
      String labeledResource =
          QaQuestionName.of(
                  projectId, locationId, qaScorecardId, qaScorecardRevisionId, qaQuestionId)
              .toString();
      QaAnswer.AnswerValue answerValue =
          QaAnswer.AnswerValue.newBuilder().setKey("yes").setBoolValue(true).build();
      FeedbackLabel feedbackLabel =
          FeedbackLabel.newBuilder()
              .setLabeledResource(labeledResource)
              .setQaAnswerLabel(answerValue)
              .build();

      CreateFeedbackLabelRequest request =
          CreateFeedbackLabelRequest.newBuilder()
              .setParent(parent)
              .setFeedbackLabelId(feedbackLabelId)
              .setFeedbackLabel(feedbackLabel)
              .build();

      FeedbackLabel response = client.createFeedbackLabel(request);
      System.out.println("Created feedback label: " + response.getName());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_feedbacklabel_create]