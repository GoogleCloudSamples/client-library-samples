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

# [START retail_v2_servingconfigservice_servingconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2

client = retail_v2.ServingConfigServiceClient()


def create_serving_config(
    location_id: str, catalog_id: str, serving_config_id: str, project_id: str
) -> None:
    """Creates a serving config in the specified catalog.

    Args:
        location_id: The Google Cloud location (for example, 'global').
        catalog_id: The Retail catalog ID (for example, 'default_catalog').
        serving_config_id: The ID to use for the ServingConfig (for example,
          'sample_serving_config'). It must be 4-63 characters, and valid
          characters are /[a-z][0-9]-_/.
        project_id: The Google Cloud project ID.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
    )
    serving_config = retail_v2.ServingConfig(
        display_name="Sample Serving Config",
        solution_types=[retail_v2.SolutionType.SOLUTION_TYPE_SEARCH],
    )

    try:
        response = client.create_serving_config(
            parent=parent,
            serving_config=serving_config,
            serving_config_id=serving_config_id,
        )
        print(f"Created serving config: {response.name}")
    except google.api_core.exceptions.AlreadyExists as exc:
        print(
            f"Error: Verify that the serving config ID is unique within the catalog: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: CreateServingConfig request failed for serving config {serving_config_id} in catalog {catalog_id}, project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END retail_v2_servingconfigservice_servingconfig_create]