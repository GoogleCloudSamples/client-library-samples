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

# [START discoveryengine_v1alpha_servingconfigservice_servingconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.ServingConfigServiceClient()


def list_serving_configs(
    location_id: str, data_store_id: str, project_id: str
) -> None:
    """Lists serving configurations for a data store.

    Args:
        location_id: The Google Cloud location where the service is located (for example, 'global').
        data_store_id: The unique identifier of the DataStore.
        project_id: The Google Cloud project ID.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1alpha.ListServingConfigsRequest(parent=parent)

    try:
        pager = client.list_serving_configs(request=request)
        count = 0
        for serving_config in pager:
            count += 1
            print(f"Serving config resource name: {serving_config.name}")
            print(f"Display name: {serving_config.display_name}")
            print(f"Solution type: {serving_config.solution_type}")
        print(f"Total serving configs listed: {count}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list serving configs for project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1alpha_servingconfigservice_servingconfigs_list]