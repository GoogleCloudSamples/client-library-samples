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

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_adaptivemtsentences_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.translate.v3.AdaptiveMtFileName;
import com.google.cloud.translate.v3.AdaptiveMtSentence;
import com.google.cloud.translate.v3.ListAdaptiveMtSentencesRequest;
import com.google.cloud.translate.v3.TranslationServiceClient;

public class ListAdaptiveMtSentences {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String datasetId = "example-dataset_id";
    String fileId = "example-file_id";
    listAdaptiveMtSentences(projectId, locationId, datasetId, fileId);
  }

  public static void listAdaptiveMtSentences(
      String projectId, String locationId, String datasetId, String fileId) throws Exception {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String parent = AdaptiveMtFileName.of(projectId, locationId, datasetId, fileId).toString();
      ListAdaptiveMtSentencesRequest request =
          ListAdaptiveMtSentencesRequest.newBuilder().setParent(parent).build();

      for (AdaptiveMtSentence sentence : client.listAdaptiveMtSentences(request).iterateAll()) {
        System.out.println("Sentence name: " + sentence.getName());
        System.out.println("Source sentence: " + sentence.getSourceSentence());
        System.out.println("Target sentence: " + sentence.getTargetSentence());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAdaptiveMtSentences request failed for file "
              + fileId
              + " in dataset "
              + datasetId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END translate_v3_translationservice_adaptivemtsentences_list]