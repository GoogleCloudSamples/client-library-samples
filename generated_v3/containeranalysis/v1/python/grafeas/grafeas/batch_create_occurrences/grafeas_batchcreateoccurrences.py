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

# [START containeranalysis_v1_grafeas_occurrences_batchcreate]
import sys

from google.api_core import exceptions
from google.cloud.devtools import containeranalysis_v1
from grafeas import grafeas_v1


def batch_create_occurrences(project_id: str) -> None:
    """Creates occurrences in batch for a project.

    Args:
        project_id: Google Cloud project ID in which occurrences are created.
    """
    # Initialize the Grafeas client via ContainerAnalysisClient to configure
    # the service endpoint and credentials.
    client = containeranalysis_v1.ContainerAnalysisClient()
    grafeas_client = client.get_grafeas_client()

    parent = f"projects/{project_id}"
    occurrences = [
        grafeas_v1.Occurrence(
            resource_uri=(
                f"https://gcr.io/{project_id}/example-image@"
                "sha256:1234567890abcdef1234567890abcdef"
                "1234567890abcdef1234567890abcdef"
            ),
            note_name=f"projects/{project_id}/notes/example-note",
            attestation=grafeas_v1.AttestationOccurrence(
                serialized_payload=b"example-payload"
            ),
        )
    ]

    try:
        response = grafeas_client.batch_create_occurrences(
            parent=parent,
            occurrences=occurrences,
        )
        for occurrence in response.occurrences:
            print(f"Resource ID: {occurrence.name}")
            print(f"Creation Date: {occurrence.create_time}")
            print(f"Kind: {occurrence.kind}")
            print(f"Note Name: {occurrence.note_name}")
            print(f"Resource URI: {occurrence.resource_uri}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to batch create occurrences in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END containeranalysis_v1_grafeas_occurrences_batchcreate]