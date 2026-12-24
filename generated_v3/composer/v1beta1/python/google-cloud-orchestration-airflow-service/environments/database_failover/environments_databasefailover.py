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

# [START composer_v1beta1_environments_database_failover]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def database_failover(project_id: str, location_id: str, environment_id: str) -> None:
    """Triggers database failover for a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID containing the environment.
        location_id: The Compute Engine region (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment.
    """
    environment_path = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )

    request = service_v1beta1.DatabaseFailoverRequest(
        environment=environment_path,
    )

    operation = None
    try:
        # Database failover is a long-running operation.
        operation = client.database_failover(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")

        operation.result()
        print(f"Database failover completed for {environment_id}.")
    except TypeError:
        # The v1beta1 LRO returns a v1.Environment payload instead of v1beta1.DatabaseFailoverResponse.
        if operation is None or not (
            operation.operation.done and operation.operation.HasField("response")
        ):
            print(
                f"error: database failover failed for project_id={project_id}, "
                f"location_id={location_id}, environment_id={environment_id}",
                file=sys.stderr,
            )
            raise
        print(f"Database failover completed for {environment_id}.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: database failover failed for project_id={project_id}, "
            f"location_id={location_id}, environment_id={environment_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_database_failover]