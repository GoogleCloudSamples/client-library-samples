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

# [START retail_v2beta_catalogservice_replace_catalog_attribute]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta
from google.protobuf import field_mask_pb2

client = retail_v2beta.CatalogServiceClient()


def replace_catalog_attribute(
    location_id: str, catalog_id: str, project_id: str
) -> None:
    """Replaces a catalog attribute in a Retail catalog.

    Args:
        location_id: The Google Cloud location where the catalog is located (typically 'global').
        catalog_id: The ID of the Retail catalog, such as 'default_catalog'.
        project_id: The Google Cloud project ID.
    """
    catalog_attribute = retail_v2beta.CatalogAttribute(
        key="brands",
        retrievable_option=retail_v2beta.CatalogAttribute.RetrievableOption.RETRIEVABLE_ENABLED,
    )
    attributes_config = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"{catalog_id}/attributesConfig"
    )
    update_mask = field_mask_pb2.FieldMask(paths=["retrievable_option"])

    request = retail_v2beta.ReplaceCatalogAttributeRequest(
        attributes_config=attributes_config,
        catalog_attribute=catalog_attribute,
        update_mask=update_mask,
    )

    try:
        response = client.replace_catalog_attribute(request=request)
        print(f"Replaced catalog attribute: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ReplaceCatalogAttribute request failed for catalog {catalog_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_catalogservice_replace_catalog_attribute]