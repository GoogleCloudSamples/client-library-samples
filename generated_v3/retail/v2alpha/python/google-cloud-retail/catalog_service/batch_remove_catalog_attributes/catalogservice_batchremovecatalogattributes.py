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

# [START retail_v2alpha_catalogservice_batch_remove_catalog_attributes]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.CatalogServiceClient()


def batch_remove_catalog_attributes(
    location_id: str, catalog_id: str, project_id: str
) -> None:
    """Removes catalog attributes from the catalog configuration.

    Args:
        location_id: The Google Cloud location where the catalog is located,
          such as 'global'.
        catalog_id: The ID of the catalog, such as 'default_catalog'.
        project_id: The Google Cloud project ID.
    """
    attribute_keys = ["size", "color"]
    attributes_config = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"{catalog_id}/attributesConfig"
    )

    request = retail_v2alpha.BatchRemoveCatalogAttributesRequest(
        attributes_config=attributes_config,
        attribute_keys=attribute_keys,
    )

    try:
        response = client.batch_remove_catalog_attributes(request=request)
        print(
            f"Deleted catalog attributes: {response.deleted_catalog_attributes}"
        )
        print(f"Reset catalog attributes: {response.reset_catalog_attributes}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the attributes configuration exists and the IDs are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: BatchRemoveCatalogAttributes request failed for catalog"
            f" {catalog_id} in location {location_id} and project"
            f" {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2alpha_catalogservice_batch_remove_catalog_attributes]