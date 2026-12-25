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

# [START composer_v1beta1_environments_save_snapshot]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def save_snapshot(
    project_id: str,
    location_id: str,
    environment_id: str,
    snapshot_location: str,
) -> None:
    """Saves a snapshot of an existing Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Cloud Composer
          environment is located (for example, 'us-central1').
        environment_id: The identifier of the Cloud Composer environment to
          snapshot.
        snapshot_location: The Cloud Storage location where the snapshot is
          stored, formatted as a Cloud Storage URI (for example,
          'gs://example-bucket/snapshots').
    """
    environment_name = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )

    request = service_v1beta1.SaveSnapshotRequest(
        environment=environment_name,
        snapshot_location=snapshot_location,
    )

    try:
        operation = client.save_snapshot(request=request)
        response = operation.result()
    except TypeError as error:
        if not (
            operation.operation.done
            and operation.operation.response.type_url.endswith(".SaveSnapshotResponse")
        ):
            print(
                f"error: failed to save snapshot for environment '{environment_id}' "
                f"in project '{project_id}', location '{location_id}', "
                f"snapshot_location '{snapshot_location}': {error}",
                file=sys.stderr,
            )
            raise
        response = service_v1beta1.SaveSnapshotResponse.deserialize(
            operation.operation.response.value
        )
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to save snapshot for environment '{environment_id}' "
            f"in project '{project_id}', location '{location_id}', "
            f"snapshot_location '{snapshot_location}': {error}",
            file=sys.stderr,
        )
        raise

    print(f"Snapshot saved: {response.snapshot_path}")
# [END composer_v1beta1_environments_save_snapshot]