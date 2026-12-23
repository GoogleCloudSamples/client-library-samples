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

# [START bigquerydatatransfer_v1_datatransferservice_transferconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datatransfer_v1

client = bigquery_datatransfer_v1.DataTransferServiceClient()


def get_transfer_config(project_id: str, transfer_config_id: str, location_id: str) -> None:
    """Retrieve a BigQuery Data Transfer Service configuration.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        transfer_config_id: The server-generated ID of the transfer config (usually a UUID, for example '1234a567-0000-2345-6789-1234567890ab'). Read this from an existing transfer config.
        location_id: The Google Cloud region or location of the transfer config (for example, 'us-central1' or 'us').
    """
    name = f"projects/{project_id}/locations/{location_id}/transferConfigs/{transfer_config_id}"

    request = bigquery_datatransfer_v1.GetTransferConfigRequest(
        name=name,
    )

    try:
        response = client.get_transfer_config(request=request)
        print(f"Transfer configuration name: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Data source ID: {response.data_source_id}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get transfer config {transfer_config_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerydatatransfer_v1_datatransferservice_transferconfig_get]