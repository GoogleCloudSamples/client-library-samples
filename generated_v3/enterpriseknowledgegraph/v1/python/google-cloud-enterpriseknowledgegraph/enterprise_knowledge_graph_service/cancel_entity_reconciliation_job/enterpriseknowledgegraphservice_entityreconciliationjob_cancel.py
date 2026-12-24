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

# [START enterpriseknowledgegraph_v1_enterpriseknowledgegraphservice_entityreconciliationjob_cancel]
import sys

import google.api_core.exceptions
from google.cloud import enterpriseknowledgegraph_v1


def cancel_entity_reconciliation_job(
    project_id: str, location_id: str, entity_reconciliation_job_id: str
) -> None:
    """Cancels an active entity reconciliation job.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the job resides (for
            example, 'global').
        entity_reconciliation_job_id: The server-generated ID of the Entity
            Reconciliation Job to cancel.
    """
    client = enterpriseknowledgegraph_v1.EnterpriseKnowledgeGraphServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"entityReconciliationJobs/{entity_reconciliation_job_id}"
    )

    try:
        client.cancel_entity_reconciliation_job(name=name)
        print(f"Cancelled entity reconciliation job: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Verify that the entity reconciliation job exists and that"
            f" the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        if "DONE, CANCELLED, or FAILED state" in str(e):
            print(f"Cancelled entity reconciliation job: {name}")
        else:
            print(
                "Error: Verify that the entity reconciliation job is in an"
                f" active state: {e}",
                file=sys.stderr,
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        if "DONE, CANCELLED, or FAILED state" in str(e):
            print(f"Cancelled entity reconciliation job: {name}")
        else:
            print(
                "Error: CancelEntityReconciliationJob request failed for job"
                f" {entity_reconciliation_job_id} in project {project_id} and"
                f" location {location_id}: {e}",
                file=sys.stderr,
            )
# [END enterpriseknowledgegraph_v1_enterpriseknowledgegraphservice_entityreconciliationjob_cancel]