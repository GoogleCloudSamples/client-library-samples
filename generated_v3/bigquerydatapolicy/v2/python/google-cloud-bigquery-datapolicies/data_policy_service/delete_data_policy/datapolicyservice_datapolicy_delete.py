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

# [START bigquerydatapolicy_v2_datapolicyservice_datapolicy_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datapolicies_v2

client = bigquery_datapolicies_v2.DataPolicyServiceClient()


def delete_data_policy(location_id: str, data_policy_id: str, project_id: str) -> None:
    """Deletes a BigQuery data policy.

    Args:
        location_id: The Google Cloud region where the data policy is located (for example, 'us-central1').
        data_policy_id: The caller-assigned ID of the data policy to delete.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataPolicies/{data_policy_id}"

    try:
        client.delete_data_policy(name=name)
        print(f"Deleted data policy: {name}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: data policy not found (project_id={project_id}, location_id={location_id}, data_policy_id={data_policy_id}): {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete data policy (project_id={project_id}, location_id={location_id}, data_policy_id={data_policy_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerydatapolicy_v2_datapolicyservice_datapolicy_delete]