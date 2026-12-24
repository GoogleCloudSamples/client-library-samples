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

package com.google.cloud.parametermanager.v1;

// [START parametermanager_v1_parametermanager_parameterversion_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.parametermanager.v1.ParameterManagerClient;
import com.google.cloud.parametermanager.v1.ParameterVersion;
import java.io.IOException;

public class GetParameterVersion {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String parameterId = "example-parameter_id";
    String parameterVersionId = "example-parameter_version_id";
    getParameterVersion(projectId, locationId, parameterId, parameterVersionId);
  }

  public static void getParameterVersion(
      String projectId, String locationId, String parameterId, String parameterVersionId)
      throws Exception {
    try (ParameterManagerClient client = ParameterManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/parameters/%s/versions/%s",
              projectId, locationId, parameterId, parameterVersionId);

      ParameterVersion response = client.getParameterVersion(name);

      System.out.println("Retrieved parameter version: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetParameterVersion request failed for parameter version %s of parameter %s in location %s, project %s: %s",
              parameterVersionId, parameterId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create client: " + e.getMessage());
    }
  }
}
// [END parametermanager_v1_parametermanager_parameterversion_get]