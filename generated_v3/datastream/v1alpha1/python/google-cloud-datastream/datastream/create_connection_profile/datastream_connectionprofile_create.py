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

# [START datastream_v1alpha1_datastream_connectionprofile_create]
import sys

import google.api_core.exceptions
from google.cloud import datastream_v1alpha1

client = datastream_v1alpha1.DatastreamClient()


def create_connection_profile(
    connection_profile_id: str, project_id: str, location_id: str, bucket_id: str
) -> None:
    """Creates a Datastream connection profile for Cloud Storage.

    Args:
        connection_profile_id: The identifier for the connection profile.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the connection profile.
        bucket_id: The name of the Cloud Storage bucket to associate.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    connection_profile = datastream_v1alpha1.ConnectionProfile(
        display_name="Sample Connection Profile",
        gcs_profile=datastream_v1alpha1.GcsProfile(
            bucket_name=bucket_id,
            root_path="/",
        ),
        no_connectivity=datastream_v1alpha1.NoConnectivitySettings(),
    )

    try:
        operation = client.create_connection_profile(
            parent=parent,
            connection_profile_id=connection_profile_id,
            connection_profile=connection_profile,
        )
        response = operation.result()
        print(f"Created connection profile: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the connection profile ID does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateConnectionProfile request failed for {connection_profile_id} in {location_id} under project {project_id}: {e}",
            file=sys.stderr,
        )
# [END datastream_v1alpha1_datastream_connectionprofile_create]