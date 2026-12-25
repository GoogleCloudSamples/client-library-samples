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

package com.google.cloud.security.privateca.v1;

// [START privateca_v1_certificateauthorityservice_capool_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.security.privateca.v1.CaPool;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import com.google.cloud.security.privateca.v1.LocationName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateCaPool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String caPoolId = "example-ca_pool_id";
    createCaPool(projectId, locationId, caPoolId);
  }

  public static void createCaPool(String projectId, String locationId, String caPoolId)
      throws Exception {
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      CaPool caPool = CaPool.newBuilder().setTier(CaPool.Tier.ENTERPRISE).build();

      CaPool response =
          client.createCaPoolAsync(parent, caPool, caPoolId).get(5, TimeUnit.MINUTES);
      System.out.println("Created CA pool: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify that the CA pool ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateCaPool request failed for CA pool %s in project %s, location %s: %s",
              caPoolId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof AlreadyExistsException) {
        System.err.println(
            "Error: Verify that the CA pool ID is unique: " + e.getCause().getMessage());
      } else {
        System.err.println(
            String.format(
                "Error: CreateCaPool operation failed for CA pool %s in project %s, location %s: %s",
                caPoolId, projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          String.format(
              "Error: CreateCaPool operation was interrupted for CA pool %s in project %s, location %s: %s",
              caPoolId, projectId, locationId, e.getMessage()));
    } catch (TimeoutException e) {
      System.err.println(
          String.format(
              "Error: CreateCaPool operation timed out for CA pool %s in project %s, location %s: %s",
              caPoolId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize CertificateAuthorityServiceClient: %s", e.getMessage()));
    }
  }
}
// [END privateca_v1_certificateauthorityservice_capool_create]