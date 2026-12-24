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

# [START retail_v2beta_servingconfigservice_servingconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta

client = retail_v2beta.ServingConfigServiceClient()


def list_serving_configs(location_id: str, catalog_id: str, project_id: str) -> None:
    """Lists serving configurations in a Retail catalog.

    Args:
        location_id: The Google Cloud location (Retail services typically use 'global').
        catalog_id: The ID of the Retail catalog, typically 'default_catalog'.
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = retail_v2beta.ListServingConfigsRequest(parent=parent)

    try:
        response = client.list_serving_configs(request=request)
        for serving_config in response:
            print(f"Serving Config: {serving_config.name}")
            print(f"Display Name: {serving_config.display_name}")
            print(f"Model ID: {serving_config.model_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListServingConfigs request failed for catalog {catalog_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_servingconfigservice_servingconfigs_list]