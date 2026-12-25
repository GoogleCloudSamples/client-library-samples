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

# [START retail_v2beta_catalogservice_remove_catalog_attribute]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.CatalogServiceClient()


def remove_catalog_attribute(
    location_id: str, catalog_id: str, key: str, project_id: str
) -> None:
    """Removes a catalog attribute from the specified attributes config.

    Args:
        location_id: The Google Cloud location ID, typically 'global' for Cloud Retail.
        catalog_id: The ID of the Retail catalog, typically 'default_catalog'.
        key: The attribute key of the CatalogAttribute to remove, such as 'attributes.custom_attribute' or 'brands'.
        project_id: The Google Cloud project ID.
    """
    attributes_config = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/attributesConfig"
    )

    request = retail_v2beta.RemoveCatalogAttributeRequest(
        attributes_config=attributes_config,
        key=key,
    )

    try:
        response = client.remove_catalog_attribute(request=request)
        print(f"Removed catalog attribute '{key}' from: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog and attribute key exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RemoveCatalogAttribute request failed for key {key} in "
            f"catalog {catalog_id}, location {location_id}, and project {project_id}: {e}",
            file=sys.stderr,
        )


# [END retail_v2beta_catalogservice_remove_catalog_attribute]