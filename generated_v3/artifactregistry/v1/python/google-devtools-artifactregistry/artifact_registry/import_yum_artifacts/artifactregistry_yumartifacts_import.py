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

# [START artifactregistry_v1_artifactregistry_import_yum_artifacts]
import sys

import google.api_core.exceptions
from google.cloud import artifactregistry_v1


def import_yum_artifacts(
    project_id: str, location_id: str, repository_id: str
) -> None:
    """Imports Yum artifacts from Cloud Storage into an Artifact Registry repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the repository is located.
        repository_id: The repository ID of the Yum repository in Artifact Registry.
    """
    client = artifactregistry_v1.ArtifactRegistryClient()

    parent = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    gcs_source = artifactregistry_v1.ImportYumArtifactsGcsSource(
        uris=[f"gs://{project_id}-{repository_id}/packages/example.rpm"],
        use_wildcards=False,
    )

    request = artifactregistry_v1.ImportYumArtifactsRequest(
        parent=parent,
        gcs_source=gcs_source,
    )

    try:
        operation = client.import_yum_artifacts(request=request)
        print("Waiting for operation to complete...")
        response = operation.result()

        for artifact in response.yum_artifacts:
            print(f"Architecture: {artifact.architecture}")
            print(f"Package Name: {artifact.package_name}")
            print(f"Package Type: {artifact.package_type.name}")
            print(f"Resource ID: {artifact.name}")

        if response.errors:
            for error_info in response.errors:
                print(
                    f"error: import_yum_artifacts failed for project_id={project_id} "
                    f"location_id={location_id} repository_id={repository_id}: "
                    f"{error_info.error.message}",
                    file=sys.stderr,
                )
            raise RuntimeError(
                f"ImportYumArtifacts completed with {len(response.errors)} error(s)"
            )
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: import_yum_artifacts failed for project_id={project_id} "
            f"location_id={location_id} repository_id={repository_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END artifactregistry_v1_artifactregistry_import_yum_artifacts]