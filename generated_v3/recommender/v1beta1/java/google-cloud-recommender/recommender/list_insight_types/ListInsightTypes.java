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

package com.google.cloud.recommender.v1beta1;

// [START recommender_v1beta1_recommender_insighttypes_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.recommender.v1beta1.InsightType;
import com.google.cloud.recommender.v1beta1.ListInsightTypesRequest;
import com.google.cloud.recommender.v1beta1.RecommenderClient;

public class ListInsightTypes {

  public static void main(String[] args) throws Exception {
    listInsightTypes();
  }

  public static void listInsightTypes() throws Exception {
    // Initialize the client using Application Default Credentials (ADC)
    try (RecommenderClient client = RecommenderClient.create()) {
      ListInsightTypesRequest request = ListInsightTypesRequest.newBuilder().build();
      // Iterate over all supported insight types
      for (InsightType insightType : client.listInsightTypes(request).iterateAll()) {
        System.out.println("Insight type: " + insightType.getName());
      }
    } catch (ApiException e) {
      System.err.println("Error: ListInsightTypes request failed: " + e.getMessage());
    }
  }
}
// [END recommender_v1beta1_recommender_insighttypes_list]