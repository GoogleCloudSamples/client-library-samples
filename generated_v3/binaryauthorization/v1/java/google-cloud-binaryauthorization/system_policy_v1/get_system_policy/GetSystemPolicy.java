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

package com.google.protos.google.cloud.binaryauthorization.v1;

// [START binaryauthorization_v1_systempolicyv1_systempolicy_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.protos.google.cloud.binaryauthorization.v1.Resources.Policy;
import com.google.protos.google.cloud.binaryauthorization.v1.SystemPolicyV1Client;
import java.io.IOException;

public class GetSystemPolicy {

  public static void main(String[] args) throws Exception {
    // Specify the Google Cloud location where the system policy is evaluated.
    String locationId = "global";
    getSystemPolicy(locationId);
  }

  public static void getSystemPolicy(String locationId) throws Exception {
    try (SystemPolicyV1Client client = SystemPolicyV1Client.create()) {
      String name = String.format("locations/%s/policy", locationId);

      Policy policy = client.getSystemPolicy(name);
      System.out.println("System policy retrieved: " + policy.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetSystemPolicy request failed for location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create SystemPolicyV1Client: " + e.getMessage());
    }
  }
}
// [END binaryauthorization_v1_systempolicyv1_systempolicy_get]