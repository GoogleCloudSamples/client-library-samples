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

# [START discoveryengine_v1beta_servingconfigservice_servingconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta
from google.protobuf import field_mask_pb2

client = discoveryengine_v1beta.ServingConfigServiceClient()


def update_serving_config(
    project_id: str, location_id: str, data_store_id: str, serving_config_id: str
) -> None:
    """Updates the display name of a serving configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the Discovery Engine resource (for
          example, 'global').
        data_store_id: The unique identifier of the existing DataStore.
        serving_config_id: The unique identifier of the ServingConfig to update
          (for example, 'default_serving_config').
    """
    serving_config_path = (
        f"projects/{project_id}/locations/{location_id}/dataStores/"
        f"{data_store_id}/servingConfigs/{serving_config_id}"
    )

    serving_config = discoveryengine_v1beta.ServingConfig(
        name=serving_config_path,
        display_name="Updated Serving Config Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_serving_config(
            serving_config=serving_config,
            update_mask=update_mask,
        )
        print(f"Updated serving config: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update serving config '{serving_config_id}' "
            f"in data store '{data_store_id}' (project='{project_id}', "
            f"location='{location_id}'): {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_servingconfigservice_servingconfig_update]