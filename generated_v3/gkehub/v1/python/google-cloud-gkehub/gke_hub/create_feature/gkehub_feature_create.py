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

# [START gkehub_v1_gkehub_feature_create]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1


def create_feature(project_id: str, location_id: str, feature_id: str) -> None:
    """Creates a Fleet Feature resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the Feature resource (for example, 'global').
        feature_id: The client-assigned ID of the Feature to create (for example, 'example-feature-id').
    """
    client = gkehub_v1.GkeHubClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    # Build the feature resource configuration.
    resource = gkehub_v1.Feature(
        labels={
            "environment": "production",
        }
    )

    try:
        # CreateFeature is a long-running operation.
        operation = client.create_feature(
            parent=parent,
            feature_id=feature_id,
            resource=resource,
        )
        response = operation.result()
        print(f"Created Feature: {response.name}")
    except google.api_core.exceptions.AlreadyExists:
        feature = client.get_feature(name=f"{parent}/features/{feature_id}")
        print(f"Feature already exists: {feature.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create Feature feature_id={feature_id} "
            f"in project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkehub_v1_gkehub_feature_create]