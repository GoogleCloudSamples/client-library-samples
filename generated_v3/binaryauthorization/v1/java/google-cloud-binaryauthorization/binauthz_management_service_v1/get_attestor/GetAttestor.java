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

// [START binaryauthorization_v1_binauthzmanagementservicev1_attestor_get]
import com.google.protos.google.cloud.binaryauthorization.v1.AttestorName;
import com.google.protos.google.cloud.binaryauthorization.v1.BinauthzManagementServiceV1Client;
import com.google.protos.google.cloud.binaryauthorization.v1.Resources.Attestor;
import java.io.IOException;

public class GetAttestor {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String attestorId = "example-attestor-id";
    getAttestor(projectId, attestorId);
  }

  public static void getAttestor(String projectId, String attestorId) throws IOException {
    // Initialize the client. The client is reusable for multiple requests.
    try (BinauthzManagementServiceV1Client client = BinauthzManagementServiceV1Client.create()) {
      String name = AttestorName.of(projectId, attestorId).toString();
      Attestor attestor = client.getAttestor(name);
      System.out.println("Attestor retrieved: " + attestor.getName());
    }
  }
}
// [END binaryauthorization_v1_binauthzmanagementservicev1_attestor_get]