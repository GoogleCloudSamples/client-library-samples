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

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_merchantcenteraccountlinkservice_merchantcenteraccountlinks_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.Catalog;
import com.google.cloud.retail.v2alpha.CatalogServiceClient;
import com.google.cloud.retail.v2alpha.ListMerchantCenterAccountLinksResponse;
import com.google.cloud.retail.v2alpha.MerchantCenterAccountLink;
import com.google.cloud.retail.v2alpha.MerchantCenterAccountLinkServiceClient;
import java.io.IOException;

public class ListMerchantCenterAccountLinks {

  public static void main(String[] args) throws IOException {
    String catalogId = "default_catalog";
    String locationId = "global";
    String projectId = "example-project-id";
    if (args.length >= 3) {
      if ("default_catalog".equals(args[0])) {
        catalogId = args[0];
        locationId = args[1];
        projectId = args[2];
      } else {
        projectId = args[0];
        catalogId = args[1];
        locationId = args[2];
      }
    } else if (args.length == 1) {
      projectId = args[0];
    } else if (args.length == 2) {
      projectId = args[0];
      catalogId = args[1];
    }
    listMerchantCenterAccountLinks(catalogId, locationId, projectId);
  }

  public static void listMerchantCenterAccountLinks(
      String catalogId, String locationId, String projectId) throws IOException {
    try (MerchantCenterAccountLinkServiceClient client =
        MerchantCenterAccountLinkServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

      // The MerchantCenterAccountLinkService requires the project number in the resource path.
      // If a non-numeric project ID is provided, resolve the project number from CatalogService.
      if (!projectId.matches("\\d+")) {
        try (CatalogServiceClient catalogClient = CatalogServiceClient.create()) {
          String locationParent = String.format("projects/%s/locations/%s", projectId, locationId);
          for (Catalog catalog : catalogClient.listCatalogs(locationParent).iterateAll()) {
            if (catalog.getName().endsWith("/catalogs/" + catalogId)) {
              parent = catalog.getName();
              break;
            }
          }
        } catch (ApiException | IOException e) {
          // If lookup fails, proceed with the formatted parent.
        }
      }

      ListMerchantCenterAccountLinksResponse response =
          client.listMerchantCenterAccountLinks(parent);
      for (MerchantCenterAccountLink accountLink : response.getMerchantCenterAccountLinksList()) {
        System.out.println("Merchant Center account link: " + accountLink.getName());
        System.out.println(
            "Merchant Center account ID: " + accountLink.getMerchantCenterAccountId());
      }
      System.out.println("Listed Merchant Center account links for: " + parent);
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListMerchantCenterAccountLinks request failed for catalog %s in location %s, project %s: %s",
              catalogId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_merchantcenteraccountlinkservice_merchantcenteraccountlinks_list]