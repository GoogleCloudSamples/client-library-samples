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

# [START bigquerydatatransfer_v1_datatransferservice_transferconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datatransfer_v1

client = bigquery_datatransfer_v1.DataTransferServiceClient()


def list_transfer_configs(project_id: str, location_id: str) -> None:
    """Lists BigQuery Data Transfer Service configurations in a specified location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or multi-region for BigQuery transfer configurations.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = bigquery_datatransfer_v1.ListTransferConfigsRequest(parent=parent)

    try:
        response = client.list_transfer_configs(request=request)
        for config in response:
            print(f"Name: {config.name}, Display Name: {config.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the project and location exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListTransferConfigs request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigquerydatatransfer_v1_datatransferservice_transferconfigs_list]