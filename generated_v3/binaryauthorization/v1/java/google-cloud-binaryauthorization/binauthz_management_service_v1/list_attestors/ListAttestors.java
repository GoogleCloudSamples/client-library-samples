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

package com.google.cloud.binaryauthorization.v1;

// [START binaryauthorization_v1_binauthzmanagementservicev1_attestors_list]
import com.google.protos.google.cloud.binaryauthorization.v1.BinauthzManagementServiceV1Client;
import com.google.protos.google.cloud.binaryauthorization.v1.Resources.Attestor;
import java.io.IOException;

public class ListAttestors {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listAttestors(projectId);
  }

  public static void listAttestors(String projectId) throws IOException {
    try (BinauthzManagementServiceV1Client client =
        BinauthzManagementServiceV1Client.create()) {
      String parent = String.format("projects/%s", projectId);
      for (Attestor attestor : client.listAttestors(parent).iterateAll()) {
        System.out.println("Attestor: " + attestor.getName());
      }
    }
  }
}
// [END binaryauthorization_v1_binauthzmanagementservicev1_attestors_list]