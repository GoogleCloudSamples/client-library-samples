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

# [START clouddeploy_v1_clouddeploy_release_create]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def create_release(
    project_id: str,
    release_id: str,
    skaffold_config_uri: str,
    delivery_pipeline_id: str,
    location_id: str,
) -> None:
    """Use the create_release method

    Args:
        project_id: The Google Cloud project ID (for example, 'test-project').
        release_id: Caller-chosen ID for the new Release. Must match
          '[a-z]([a-z0-9-]{0,61}[a-z0-9])?'.
        skaffold_config_uri: Cloud Storage URI of the tar.gz archive containing
          the Skaffold configuration (for example,
          'gs://test-bucket/skaffold.tar.gz').
        delivery_pipeline_id: ID of the parent Delivery Pipeline.
        location_id: The Google Cloud region ID (for example, 'us-central1').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/deliveryPipelines/"
        f"{delivery_pipeline_id}"
    )
    release = deploy_v1.Release(
        description="Sample release",
        skaffold_config_uri=skaffold_config_uri,
    )

    try:
        operation = client.create_release(
            parent=parent,
            release_id=release_id,
            release=release,
        )
        response = operation.result()
        print(f"Release created: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Specify a unique release ID or verify if the release already exists: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the delivery pipeline exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateRelease request failed for release {release_id} in delivery pipeline {delivery_pipeline_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_release_create]