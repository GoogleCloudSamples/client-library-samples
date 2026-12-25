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

# [START composer_v1_environments_database_failover]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def database_failover(project_id: str, location_id: str, environment_id: str) -> None:
    """Triggers database failover for a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the environment is located (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment.
    """
    environment_path = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )
    request = service_v1.DatabaseFailoverRequest(
        environment=environment_path,
    )

    try:
        operation = client.database_failover(request=request)
        print("Waiting for database failover operation to complete...")
        try:
            operation.result()
        except TypeError:
            if (
                not operation.operation.done
                or operation.operation.HasField("error")
                or operation.operation.response.TypeName()
                != "google.cloud.orchestration.airflow.service.v1.Environment"
            ):
                raise
        print(f"Database failover completed for environment: {environment_path}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: database failover failed for project_id={project_id}, "
            f"location_id={location_id}, environment_id={environment_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_database_failover]