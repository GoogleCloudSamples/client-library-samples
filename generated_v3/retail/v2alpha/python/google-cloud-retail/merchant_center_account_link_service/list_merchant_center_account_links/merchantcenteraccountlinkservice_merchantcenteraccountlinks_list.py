# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START retail_v2alpha_merchantcenteraccountlinkservice_merchantcenteraccountlinks_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha


def list_merchant_center_account_links(
    catalog_id: str, location_id: str, project_id: str
) -> None:
    """Lists Merchant Center account links under a catalog.

    Args:
        catalog_id: The catalog ID, typically 'default_catalog'.
        location_id: The Google Cloud location. Merchant Center account links
          require 'global'.
        project_id: The Google Cloud project ID or project number.
    """
    client = retail_v2alpha.MerchantCenterAccountLinkServiceClient()

    # Retail requires a numeric project number for Merchant Center account links.
    if not project_id.isdigit():
        try:
            catalog_client = retail_v2alpha.CatalogServiceClient()
            catalogs = catalog_client.list_catalogs(
                parent=f"projects/{project_id}/locations/{location_id}"
            )
            for cat in catalogs:
                parts = cat.name.split("/")
                if len(parts) >= 2 and parts[1].isdigit():
                    project_id = parts[1]
                    break
        except google.api_core.exceptions.GoogleAPICallError:
            pass

        if not project_id.isdigit():
            try:
                from google.cloud import resourcemanager_v3

                rm_client = resourcemanager_v3.ProjectsClient()
                for project in rm_client.search_projects(
                    query=f"id:{project_id}"
                ):
                    parts = project.name.split("/")
                    if len(parts) >= 2 and parts[1].isdigit():
                        project_id = parts[1]
                        break
            except (google.api_core.exceptions.GoogleAPICallError, ImportError):
                pass

    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = retail_v2alpha.ListMerchantCenterAccountLinksRequest(
        parent=parent,
    )

    try:
        response = client.list_merchant_center_account_links(request=request)
        for link in response.merchant_center_account_links:
            print(f"Merchant Center Account Link: {link.name}")
            print(f"Merchant Center Account ID: {link.merchant_center_account_id}")
            print(f"State: {link.state.name}")
        print(
            "Listed"
            f" {len(response.merchant_center_account_links)} Merchant Center"
            " account link(s)."
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListMerchantCenterAccountLinks request failed for catalog "
            f"{catalog_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_merchantcenteraccountlinkservice_merchantcenteraccountlinks_list]