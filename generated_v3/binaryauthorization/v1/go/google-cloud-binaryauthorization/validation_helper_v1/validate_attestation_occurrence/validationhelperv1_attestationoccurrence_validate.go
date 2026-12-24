// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START binaryauthorization_v1_validationhelperv1_validate_attestation_occurrence]

import (
	"context"
	"fmt"
	"io"

	binaryauthorization "cloud.google.com/go/binaryauthorization/apiv1"
	binaryauthorizationpb "cloud.google.com/go/binaryauthorization/apiv1/binaryauthorizationpb"
	grafeaspb "google.golang.org/genproto/googleapis/grafeas/v1"
)

// validateAttestationOccurrence validates an attestation occurrence against a Binary Authorization attestor.
func validateAttestationOccurrence(ctx context.Context, w io.Writer, projectID string, attestorID string, noteID string) error {
	occurrenceNote := fmt.Sprintf("projects/%s/notes/%s", projectID, noteID)
	attestor := fmt.Sprintf("projects/%s/attestors/%s", projectID, attestorID)
	occurrenceResourceURI := "gcr.io/example-project/example-image@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"
	attestation := &grafeaspb.AttestationOccurrence{
		SerializedPayload: []byte("example-payload"),
		Signatures: []*grafeaspb.Signature{
			{
				PublicKeyId: "example-key-id",
				Signature:   []byte("example-signature"),
			},
		},
	}

	client, err := binaryauthorization.NewValidationHelperClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ValidationHelperClient: %w", err)
	}
	defer client.Close()

	req := &binaryauthorizationpb.ValidateAttestationOccurrenceRequest{
		Attestor:              attestor,
		Attestation:           attestation,
		OccurrenceNote:        occurrenceNote,
		OccurrenceResourceUri: occurrenceResourceURI,
	}

	resp, err := client.ValidateAttestationOccurrence(ctx, req)
	if err != nil {
		return fmt.Errorf("validating attestation occurrence for attestor %q in project %q: %w", attestorID, projectID, err)
	}

	fmt.Fprintf(w, "Validation result: %v\n", resp.GetResult())
	if resp.GetDenialReason() != "" {
		fmt.Fprintf(w, "Denial reason: %s\n", resp.GetDenialReason())
	}

	return nil
}

// [END binaryauthorization_v1_validationhelperv1_validate_attestation_occurrence]