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

# [START retail_v2alpha_catalogservice_attributesconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha
from google.protobuf import field_mask_pb2

client = retail_v2alpha.CatalogServiceClient()


def update_attributes_config(
    project_id: str, location_id: str, catalog_id: str
) -> None:
    """Use the update_attributes_config method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the catalog.
        catalog_id: The ID of the catalog, such as 'default_catalog'.
    """
    attribute_key = "attributes.sample_attribute"
    catalog_attribute = retail_v2alpha.CatalogAttribute(
        key=attribute_key,
        indexable_option=retail_v2alpha.CatalogAttribute.IndexableOption.INDEXABLE_ENABLED,
        searchable_option=retail_v2alpha.CatalogAttribute.SearchableOption.SEARCHABLE_ENABLED,
        dynamic_facetable_option=retail_v2alpha.CatalogAttribute.DynamicFacetableOption.DYNAMIC_FACETABLE_ENABLED,
    )
    attributes_config = retail_v2alpha.AttributesConfig(
        name=f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/attributesConfig",
        catalog_attributes={attribute_key: catalog_attribute},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["catalog_attributes"])

    try:
        response = client.update_attributes_config(
            attributes_config=attributes_config,
            update_mask=update_mask,
        )
        print(f"Updated attributes configuration: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the catalog exists and the identifiers are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: UpdateAttributesConfig request failed for catalog {catalog_id} "
            f"in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2alpha_catalogservice_attributesconfig_update]