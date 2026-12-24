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

# [START bigquerydatatransfer_v1_datatransferservice_check_valid_creds]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datatransfer_v1

client = bigquery_datatransfer_v1.DataTransferServiceClient()


def check_valid_creds(project_id: str, data_source_id: str, location_id: str) -> None:
    """Checks credential validity for a BigQuery Data Transfer Service data source.

    Args:
        project_id: The Google Cloud project ID.
        data_source_id: The ID of the data source.
        location_id: The Google Cloud region or location of the BigQuery Data Transfer Service data source.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataSources/{data_source_id}"

    request = bigquery_datatransfer_v1.CheckValidCredsRequest(
        name=name,
    )

    try:
        response = client.check_valid_creds(request=request)
        print(f"Data source credential validity: {response.has_valid_creds}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CheckValidCreds request failed for data source {data_source_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigquerydatatransfer_v1_datatransferservice_check_valid_creds]