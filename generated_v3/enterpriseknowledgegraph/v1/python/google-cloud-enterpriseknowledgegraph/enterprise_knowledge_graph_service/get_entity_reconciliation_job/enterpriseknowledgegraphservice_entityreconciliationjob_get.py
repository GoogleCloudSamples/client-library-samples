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

# [START enterpriseknowledgegraph_v1_enterpriseknowledgegraphservice_entityreconciliationjob_get]
import sys

import google.api_core.exceptions
from google.cloud import enterpriseknowledgegraph_v1

client = enterpriseknowledgegraph_v1.EnterpriseKnowledgeGraphServiceClient()


def get_entity_reconciliation_job(
    project_id: str, location_id: str, entity_reconciliation_job_id: str
) -> None:
    """Gets an entity reconciliation job.

    Args:
        project_id: The Google Cloud project ID where the
          EntityReconciliationJob is located.
        location_id: The Google Cloud location where the
          EntityReconciliationJob is located.
        entity_reconciliation_job_id: The server-generated ID of the
          EntityReconciliationJob.
    """
    name = f"projects/{project_id}/locations/{location_id}/entityReconciliationJobs/{entity_reconciliation_job_id}"

    request = enterpriseknowledgegraph_v1.GetEntityReconciliationJobRequest(
        name=name
    )

    try:
        response = client.get_entity_reconciliation_job(request=request)
        print(f"Retrieved entity reconciliation job: {response.name}")
        print(f"Job state: {response.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetEntityReconciliationJob request failed for job {entity_reconciliation_job_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )


# [END enterpriseknowledgegraph_v1_enterpriseknowledgegraphservice_entityreconciliationjob_get]