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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_conversationalsearchservice_answer_query]
import com.google.cloud.discoveryengine.v1beta.AnswerQueryRequest;
import com.google.cloud.discoveryengine.v1beta.AnswerQueryResponse;
import com.google.cloud.discoveryengine.v1beta.ConversationalSearchServiceClient;
import com.google.cloud.discoveryengine.v1beta.Query;
import java.io.IOException;

public class AnswerQuery {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String engineId = "example-engine-id";
    String locationId = "global";
    answerQuery(projectId, engineId, locationId);
  }

  /**
   * Generates a grounded answer for a search query using Conversational Search.
   *
   * @param projectId Google Cloud project ID.
   * @param engineId Discovery Engine search engine ID.
   * @param locationId Discovery Engine location ID (for example, "global").
   */
  public static void answerQuery(String projectId, String engineId, String locationId)
      throws IOException {
    try (ConversationalSearchServiceClient client = ConversationalSearchServiceClient.create()) {
      Query query = Query.newBuilder().setText("What is Vertex AI Search?").build();
      String servingConfig =
          String.format(
              "projects/%s/locations/%s/collections/default_collection/engines/%s/servingConfigs/default_serving_config",
              projectId, locationId, engineId);

      AnswerQueryRequest request =
          AnswerQueryRequest.newBuilder()
              .setServingConfig(servingConfig)
              .setQuery(query)
              .build();

      AnswerQueryResponse response = client.answerQuery(request);

      System.out.println("Answer state: " + response.getAnswer().getState());
      System.out.println("Answer text: " + response.getAnswer().getAnswerText());
    }
  }
}
// [END discoveryengine_v1beta_conversationalsearchservice_answer_query]