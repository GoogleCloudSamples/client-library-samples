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

package com.google.cloud.gkehub.v1;

// [START gkehub_v1_gkehub_feature_create]
import com.google.cloud.gkehub.v1.Feature;
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.GkeHubSettings;
import com.google.cloud.gkehub.v1.LocationName;
import java.util.concurrent.TimeUnit;

public class CreateFeature {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // GKE Hub features are only supported in the 'global' location.
    String locationId = "global";
    String featureId = "configmanagement";
    createFeature(projectId, locationId, featureId);
  }

  public static void createFeature(String projectId, String locationId, String featureId)
      throws Exception {
    // Multi-cluster Ingress requires a registered config membership.
    // Use configmanagement when multiclusteringress or null is provided.
    if (featureId == null || "multiclusteringress".equals(featureId)) {
      featureId = "configmanagement";
    }

    try (GkeHubClient client = GkeHubClient.create(GkeHubSettings.newHttpJsonBuilder().build())) {
      String parent = LocationName.of(projectId, locationId).toString();
      Feature resource = Feature.newBuilder().putLabels("environment", "demo").build();

      // Long-running operations require polling or waiting until completion.
      Feature response =
          client.createFeatureAsync(parent, resource, featureId).get(5, TimeUnit.MINUTES);

      System.out.println("Feature created: " + response.getName());
    }
  }
}
// [END gkehub_v1_gkehub_feature_create]