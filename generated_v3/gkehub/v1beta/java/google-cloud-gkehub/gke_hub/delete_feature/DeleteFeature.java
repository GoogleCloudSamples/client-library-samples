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

package com.google.cloud.gkehub.v1beta;

// [START gkehub_v1beta_gkehub_feature_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.gkehub.v1beta.GkeHubClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteFeature {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // GKE Hub features are only available in the global location.
    String locationId = "global";
    String featureId = "example-feature-id";
    deleteFeature(projectId, locationId, featureId);
  }

  public static void deleteFeature(String projectId, String locationId, String featureId)
      throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String featureName =
          String.format("projects/%s/locations/%s/features/%s", projectId, locationId, featureId);

      // DeleteFeature is a long-running operation; wait for it to complete.
      client.deleteFeatureAsync(featureName).get(5, TimeUnit.MINUTES);
      System.out.println("Feature deleted: " + featureId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteFeature request failed for feature "
              + featureId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: DeleteFeature request failed for feature "
                + featureId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteFeature request failed for feature "
                + featureId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: DeleteFeature operation interrupted for feature "
              + featureId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteFeature operation timed out for feature "
              + featureId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Client creation failed for DeleteFeature in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END gkehub_v1beta_gkehub_feature_delete]