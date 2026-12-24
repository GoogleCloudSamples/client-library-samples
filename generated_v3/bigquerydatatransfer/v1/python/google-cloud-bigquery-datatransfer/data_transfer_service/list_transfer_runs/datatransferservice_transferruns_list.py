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

# [START bigquerydatatransfer_v1_datatransferservice_transferruns_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datatransfer_v1

client = bigquery_datatransfer_v1.DataTransferServiceClient()


def list_transfer_runs(
    project_id: str, transfer_config_id: str, location_id: str
) -> None:
    """Lists transfer runs for a transfer configuration.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        transfer_config_id: The server-generated ID of the transfer
          configuration.
        location_id: The Google Cloud region or location of the transfer
          configuration (for example, 'us' or 'us-central1').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"transferConfigs/{transfer_config_id}"
    )

    request = bigquery_datatransfer_v1.ListTransferRunsRequest(
        parent=parent,
    )

    try:
        response = client.list_transfer_runs(request=request)
        run_count = 0
        for transfer_run in response:
            run_count += 1
            print(
                f"Transfer run: {transfer_run.name}, "
                f"State: {transfer_run.state.name}, "
                f"Run time: {transfer_run.run_time}"
            )
        if run_count == 0:
            print(f"No transfer runs found for {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list transfer runs for project={project_id} "
            f"location={location_id} transfer_config_id={transfer_config_id}: "
            f"{error}",
            file=sys.stderr,
        )
        raise
# [END bigquerydatatransfer_v1_datatransferservice_transferruns_list]