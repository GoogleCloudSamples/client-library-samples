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

package com.google.cloud.iap.v1;

// [START iap_v1_identityawareproxyoauthservice_brands_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.iap.v1.Brand;
import com.google.cloud.iap.v1.IdentityAwareProxyOAuthServiceClient;
import com.google.cloud.iap.v1.ListBrandsRequest;
import com.google.cloud.iap.v1.ListBrandsResponse;
import java.io.IOException;

public class ListBrands {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listBrands(projectId);
  }

  public static void listBrands(String projectId) throws IOException {
    try (IdentityAwareProxyOAuthServiceClient client =
        IdentityAwareProxyOAuthServiceClient.create()) {
      String parent = String.format("projects/%s", projectId);
      ListBrandsRequest request = ListBrandsRequest.newBuilder().setParent(parent).build();
      ListBrandsResponse response = client.listBrands(request);
      for (Brand brand : response.getBrandsList()) {
        System.out.println("Brand name: " + brand.getName());
        System.out.println("Application title: " + brand.getApplicationTitle());
        System.out.println("Support email: " + brand.getSupportEmail());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListBrands request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END iap_v1_identityawareproxyoauthservice_brands_list]