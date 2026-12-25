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

# [START composer_v1beta1_environments_fetch_database_properties]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def fetch_database_properties(
    project_id: str, location_id: str, environment_id: str
) -> None:
    """Fetch database properties for a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        environment_id: The ID of the Airflow environment (for example, 'example-environment').
    """
    environment = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )

    request = service_v1beta1.FetchDatabasePropertiesRequest(
        environment=environment,
    )

    try:
        response = client.fetch_database_properties(request=request)
        print(f"Failover replica available: {response.is_failover_replica_available}")
        print(f"Primary Compute Engine zone: {response.primary_gce_zone}")
        print(f"Secondary Compute Engine zone: {response.secondary_gce_zone}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to fetch database properties for project={project_id}, "
            f"location={location_id}, environment={environment_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_fetch_database_properties]