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

# [START retail_v2alpha_servingconfigservice_servingconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha

client = retail_v2alpha.ServingConfigServiceClient()


def get_serving_config(location_id: str, catalog_id: str, serving_config_id: str, project_id: str) -> None:
    """Retrieves a serving configuration from a catalog.

    Args:
        location_id: The Google Cloud location (for example, 'global').
        catalog_id: The ID of the Catalog (for example, 'default_catalog').
        serving_config_id: The ID of the ServingConfig to retrieve (for example, 'default_search').
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/servingConfigs/{serving_config_id}"
    )

    request = retail_v2alpha.GetServingConfigRequest(name=name)

    try:
        response = client.get_serving_config(request=request)
        print(f"Retrieved serving config: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Model ID: {response.model_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the serving configuration exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetServingConfig request failed for serving config {serving_config_id} "
            f"in catalog {catalog_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_servingconfigservice_servingconfig_get]