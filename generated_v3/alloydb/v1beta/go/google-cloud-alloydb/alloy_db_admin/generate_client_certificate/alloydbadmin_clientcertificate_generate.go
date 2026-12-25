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

// [START alloydb_v1beta_alloydbadmin_generate_client_certificate]

import (
	"context"
	"crypto/rand"
	"crypto/rsa"
	"crypto/x509"
	"encoding/pem"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	alloydbpb "cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// generateClientCertificate generates a client certificate for an AlloyDB cluster.
func generateClientCertificate(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	privKey, err := rsa.GenerateKey(rand.Reader, 2048)
	if err != nil {
		return fmt.Errorf("error: rsa.GenerateKey failed for project %q, location %q, cluster %q: %w", projectID, locationID, clusterID, err)
	}
	pubASN1, err := x509.MarshalPKIXPublicKey(&privKey.PublicKey)
	if err != nil {
		return fmt.Errorf("error: x509.MarshalPKIXPublicKey failed for project %q, location %q, cluster %q: %w", projectID, locationID, clusterID, err)
	}
	pubPEM := pem.EncodeToMemory(&pem.Block{
		Type:  "PUBLIC KEY",
		Bytes: pubASN1,
	})

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("error: NewAlloyDBAdminClient failed for project %q, location %q, cluster %q: %w", projectID, locationID, clusterID, err)
	}
	defer client.Close()

	req := &alloydbpb.GenerateClientCertificateRequest{
		Parent:    parent,
		PublicKey: string(pubPEM),
	}

	resp, err := client.GenerateClientCertificate(ctx, req)
	if err != nil {
		return fmt.Errorf("error: GenerateClientCertificate failed for project %q, location %q, cluster %q: %w", projectID, locationID, clusterID, err)
	}

	fmt.Fprintf(w, "CA certificate: %s\n", resp.GetCaCert())
	fmt.Fprintf(w, "PEM certificate chain count: %d\n", len(resp.GetPemCertificateChain()))
	return nil
}

// [END alloydb_v1beta_alloydbadmin_generate_client_certificate]