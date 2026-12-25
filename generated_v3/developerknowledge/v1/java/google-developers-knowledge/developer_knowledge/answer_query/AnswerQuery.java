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

package com.google.cloud.developerknowledge.v1;

// [START developerknowledge_v1_developerknowledge_answer_query]
import com.google.developers.knowledge.v1.AnswerQueryRequest;
import com.google.developers.knowledge.v1.AnswerQueryResponse;
import com.google.developers.knowledge.v1.DeveloperKnowledgeClient;
import java.io.IOException;

public class AnswerQuery {

  public static void main(String[] args) throws IOException {
    String query = "How to create a Cloud Storage bucket?";
    answerQuery(query);
  }

  /**
   * Answers a developer documentation query using the Developer Knowledge API.
   *
   * @param query the developer documentation question to answer
   */
  public static void answerQuery(String query) throws IOException {
    // Initialize the Developer Knowledge client with Application Default Credentials.
    try (DeveloperKnowledgeClient client = DeveloperKnowledgeClient.create()) {
      AnswerQueryRequest request =
          AnswerQueryRequest.newBuilder()
              .setQuery(query)
              .build();

      AnswerQueryResponse response = client.answerQuery(request);
      if (response.hasAnswer()) {
        System.out.println("Answer Text: " + response.getAnswer().getAnswerText());
        System.out.println("Citations Count: " + response.getAnswer().getCitationsCount());
        System.out.println("References Count: " + response.getAnswer().getReferencesCount());
      } else {
        System.out.println("No answer returned.");
      }
    }
  }
}
// [END developerknowledge_v1_developerknowledge_answer_query]