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

# [START apihub_v1_apihubcollect_collect_api_data]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import timestamp_pb2

client = apihub_v1.ApiHubCollectClient(transport="rest")


def collect_api_data(
    project_id: str,
    location_id: str,
    action_id: str,
    plugin_id: str,
    instance_id: str,
) -> None:
    """Collects API data using a plugin instance in API Hub.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the API Hub instance is
          located (for example, 'us-central1').
        action_id: The action ID configured in the plugin to be used for
          collecting the API data.
        plugin_id: The identifier of the API Hub plugin (for example,
          'apigee').
        instance_id: The identifier of the plugin instance (for example,
          'example-plugin-instance').
    """
    plugin_instance = (
        f"projects/{project_id}/locations/{location_id}/plugins/{plugin_id}/"
        f"instances/{instance_id}"
    )
    location = f"projects/{project_id}/locations/{location_id}"
    collection_type = apihub_v1.CollectionType.COLLECTION_TYPE_UPSERT

    current_time = timestamp_pb2.Timestamp()
    current_time.GetCurrentTime()

    api_metadata = apihub_v1.APIMetadata(
        original_update_time=current_time,
        api=apihub_v1.Api(display_name="example-api"),
    )
    api_metadata_list = apihub_v1.ApiMetadataList(api_metadata=[api_metadata])
    api_data = apihub_v1.ApiData(api_metadata_list=api_metadata_list)

    request = apihub_v1.CollectApiDataRequest(
        location=location,
        plugin_instance=plugin_instance,
        action_id=action_id,
        collection_type=collection_type,
        api_data=api_data,
    )

    try:
        operation = client.collect_api_data(request=request)
        response = operation.result()
        print(f"Data collection completed successfully: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to collect API data for project={project_id}, "
            f"location={location_id}, plugin={plugin_id}, "
            f"instance={instance_id}, action={action_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_apihubcollect_collect_api_data]