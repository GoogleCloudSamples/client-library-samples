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

# [START retail_v2_servingconfigservice_servingconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.ServingConfigServiceClient()


def list_serving_configs(location_id: str, catalog_id: str, project_id: str) -> None:
    """List serving configurations in a catalog.

    Args:
        location_id: The Google Cloud location (use 'global' for Retail catalogs).
        catalog_id: The ID of the Retail catalog, such as 'default_catalog'.
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = retail_v2.ListServingConfigsRequest(parent=parent)

    try:
        page_result = client.list_serving_configs(request=request)
        for serving_config in page_result:
            print(f"Serving config name: {serving_config.name}")
            print(f"Display name: {serving_config.display_name}")
            print(f"Model ID: {serving_config.model_id}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the catalog exists and the resource identifiers are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListServingConfigs request failed for catalog {catalog_id} "
            f"in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2_servingconfigservice_servingconfigs_list]