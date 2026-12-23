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

# [START enterpriseknowledgegraph_v1_enterpriseknowledgegraphservice_entityreconciliationjobs_list]
import sys

import google.api_core.exceptions
from google.cloud import enterpriseknowledgegraph_v1

client = enterpriseknowledgegraph_v1.EnterpriseKnowledgeGraphServiceClient()


def list_entity_reconciliation_jobs(project_id: str, location_id: str) -> None:
    """Use the list_entity_reconciliation_jobs method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where entity reconciliation jobs are listed.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = enterpriseknowledgegraph_v1.ListEntityReconciliationJobsRequest(
        parent=parent,
    )

    try:
        response = client.list_entity_reconciliation_jobs(request=request)
        for job in response:
            print(f"Job name: {job.name}")
            print(f"Job state: {job.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListEntityReconciliationJobs request failed in location {location_id} for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END enterpriseknowledgegraph_v1_enterpriseknowledgegraphservice_entityreconciliationjobs_list]