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

package com.google.cloud.retail.v2;

// [START retail_v2_productservice_product_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.ProductServiceClient;
import java.io.IOException;

public class DeleteProduct {

  public static void main(String[] args) throws IOException {
    String productId = args.length > 0 ? args[0] : "example-product_id";
    String variantsId = args.length > 1 ? args[1] : "example-variants_id";
    deleteProduct(productId, variantsId);
  }

  public static void deleteProduct(String productId, String variantsId) throws IOException {
    String projectId = System.getenv("GOOGLE_CLOUD_PROJECT");
    if (projectId == null || projectId.isEmpty()) {
      projectId = "example-project-id";
    }

    try (ProductServiceClient client = ProductServiceClient.create()) {
      String name =
          "projects/"
              + projectId
              + "/locations/global/catalogs/default_catalog/branches/default_branch/products/"
              + productId;

      client.deleteProduct(name);
      System.out.println("Deleted product: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteProduct request failed for product "
              + productId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_productservice_product_delete]