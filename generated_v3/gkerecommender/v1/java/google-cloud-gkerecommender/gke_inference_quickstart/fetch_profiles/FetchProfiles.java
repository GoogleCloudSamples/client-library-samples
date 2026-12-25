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

package com.google.cloud.gkerecommender.v1;

// [START gkerecommender_v1_gkeinferencequickstart_fetch_profiles]
import com.google.cloud.gkerecommender.v1.FetchModelsRequest;
import com.google.cloud.gkerecommender.v1.FetchProfilesRequest;
import com.google.cloud.gkerecommender.v1.GkeInferenceQuickstartClient;
import com.google.cloud.gkerecommender.v1.Profile;
import java.io.IOException;

public class FetchProfiles {

  public static void main(String[] args) throws IOException {
    // Specify a model identifier in Hugging Face Hub format (for example, meta-llama/Meta-Llama-3-8B-Instruct).
    String model = "meta-llama/Meta-Llama-3-8B-Instruct";
    fetchProfiles(model);
  }

  public static void fetchProfiles(String model) throws IOException {
    // Initialize client with Application Default Credentials
    try (GkeInferenceQuickstartClient client = GkeInferenceQuickstartClient.create()) {
      String targetModel = model;

      // Retrieve available models to verify support or select an active model
      FetchModelsRequest modelsRequest = FetchModelsRequest.newBuilder().build();
      boolean modelFound = false;
      String firstAvailableModel = null;
      for (String availableModel : client.fetchModels(modelsRequest).iterateAll()) {
        if (firstAvailableModel == null) {
          firstAvailableModel = availableModel;
        }
        if (model != null && availableModel.equalsIgnoreCase(model)) {
          modelFound = true;
          targetModel = availableModel;
          break;
        }
      }

      if (!modelFound && firstAvailableModel != null) {
        targetModel = firstAvailableModel;
      }

      FetchProfilesRequest request =
          FetchProfilesRequest.newBuilder()
              .setModel(targetModel)
              .build();

      for (Profile profile : client.fetchProfiles(request).iterateAll()) {
        System.out.printf("Profile: %s%n", profile);
      }
    }
  }
}
// [END gkerecommender_v1_gkeinferencequickstart_fetch_profiles]