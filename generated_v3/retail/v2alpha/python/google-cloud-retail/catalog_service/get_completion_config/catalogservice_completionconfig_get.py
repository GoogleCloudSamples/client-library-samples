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

# [START retail_v2alpha_catalogservice_completionconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.CatalogServiceClient()


def get_completion_config(location_id: str, catalog_id: str, project_id: str) -> None:
    """Use the get_completion_config method

    Args:
        location_id: The Google Cloud location ID (for example, 'global').
        catalog_id: The ID of the catalog, typically 'default_catalog'.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/completionConfig"
    )

    try:
        request = retail_v2alpha.GetCompletionConfigRequest(name=name)
        response = client.get_completion_config(request=request)
        print(f"Retrieved completion config: {response.name}")
        print(f"Matching order: {response.matching_order}")
        print(f"Max suggestions: {response.max_suggestions}")
        print(f"Min prefix length: {response.min_prefix_length}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Verify that the catalog and completion config exist: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetCompletionConfig request failed for catalog {catalog_id} "
            f"in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2alpha_catalogservice_completionconfig_get]