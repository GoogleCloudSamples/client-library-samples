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

# [START retail_v2alpha_catalogservice_add_catalog_attribute]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.CatalogServiceClient()


def add_catalog_attribute(location_id: str, catalog_id: str, project_id: str) -> None:
    """Adds a catalog attribute to the attributes configuration.

    Args:
        location_id: The Google Cloud location where the catalog is hosted (typically 'global').
        catalog_id: The ID of the catalog, typically 'default_catalog'.
        project_id: The Google Cloud project ID.
    """
    attributes_config = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/attributesConfig"
    )
    catalog_attribute = retail_v2alpha.CatalogAttribute(
        key="attributes.example_attribute",
        indexable_option=retail_v2alpha.CatalogAttribute.IndexableOption.INDEXABLE_ENABLED,
        dynamic_facetable_option=retail_v2alpha.CatalogAttribute.DynamicFacetableOption.DYNAMIC_FACETABLE_ENABLED,
        searchable_option=retail_v2alpha.CatalogAttribute.SearchableOption.SEARCHABLE_ENABLED,
    )

    request = retail_v2alpha.AddCatalogAttributeRequest(
        attributes_config=attributes_config,
        catalog_attribute=catalog_attribute,
    )

    try:
        response = client.add_catalog_attribute(request=request)
        print(f"Added catalog attribute. Attributes config: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify whether the catalog attribute already exists: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog and attributes configuration exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AddCatalogAttribute failed for catalog {catalog_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_catalogservice_add_catalog_attribute]