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

# [START retail_v2_servingconfigservice_servingconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.ServingConfigServiceClient()


def get_serving_config(
    location_id: str, catalog_id: str, serving_config_id: str, project_id: str
) -> None:
    """Use the get_serving_config method

    Args:
        location_id: The Google Cloud region where the service is located (use 'global' for Retail).
        catalog_id: The ID of the catalog, such as 'default_catalog'.
        serving_config_id: The ID of the serving config to retrieve.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/servingConfigs/{serving_config_id}"

    try:
        response = client.get_serving_config(name=name)
        print(f"Serving config name: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetServingConfig request failed for serving config {serving_config_id} in project {project_id} and location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2_servingconfigservice_servingconfig_get]