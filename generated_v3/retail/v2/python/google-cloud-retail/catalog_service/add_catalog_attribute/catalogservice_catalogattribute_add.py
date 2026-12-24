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

# [START retail_v2_catalogservice_add_catalog_attribute]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.CatalogServiceClient()


def add_catalog_attribute(location_id: str, catalog_id: str, project_id: str) -> None:
    """Use the add_catalog_attribute method

    Args:
        location_id: The Google Cloud location where the catalog is hosted, such as 'global'.
        catalog_id: The ID of the catalog, such as 'default_catalog'.
        project_id: The Google Cloud project ID.
    """
    catalog_attribute = retail_v2.CatalogAttribute(
        key="attributes.sample_attribute",
        indexable_option=retail_v2.CatalogAttribute.IndexableOption.INDEXABLE_ENABLED,
        dynamic_facetable_option=retail_v2.CatalogAttribute.DynamicFacetableOption.DYNAMIC_FACETABLE_ENABLED,
        searchable_option=retail_v2.CatalogAttribute.SearchableOption.SEARCHABLE_ENABLED,
    )
    attributes_config = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/attributesConfig"
    )

    request = retail_v2.AddCatalogAttributeRequest(
        attributes_config=attributes_config,
        catalog_attribute=catalog_attribute,
    )

    try:
        response = client.add_catalog_attribute(request=request)
        print(f"Added catalog attribute. Attributes config name: {response.name}")
    except google.api_core.exceptions.AlreadyExists as exc:
        print(
            f"Error: Verify whether the catalog attribute already exists in the catalog: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: AddCatalogAttribute request failed for catalog {catalog_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2_catalogservice_add_catalog_attribute]