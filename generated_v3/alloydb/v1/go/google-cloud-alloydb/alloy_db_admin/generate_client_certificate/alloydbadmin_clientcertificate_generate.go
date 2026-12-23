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

// [START alloydb_v1_alloydbadmin_generate_client_certificate]

import (
	"context"
	"crypto/rand"
	"crypto/rsa"
	"crypto/x509"
	"encoding/pem"
	"fmt"
	"io"
	"strings"
	"time"

	alloydb "cloud.google.com/go/alloydb/apiv1"
	alloydbpb "cloud.google.com/go/alloydb/apiv1/alloydbpb"
	"google.golang.org/protobuf/types/known/durationpb"
)

// generateClientCertificate generates a client certificate to authenticate with an AlloyDB cluster.
func generateClientCertificate(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	privateKey, err := rsa.GenerateKey(rand.Reader, 2048)
	if err != nil {
		return fmt.Errorf("rsa.GenerateKey failed: %w", err)
	}
	pubASN1, err := x509.MarshalPKIXPublicKey(&privateKey.PublicKey)
	if err != nil {
		return fmt.Errorf("x509.MarshalPKIXPublicKey failed: %w", err)
	}
	pubPEM := pem.EncodeToMemory(&pem.Block{
		Type:  "PUBLIC KEY",
		Bytes: pubASN1,
	})

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.GenerateClientCertificateRequest{
		Parent:       parent,
		CertDuration: durationpb.New(24 * time.Hour),
		PublicKey:    string(pubPEM),
	}

	resp, err := client.GenerateClientCertificate(ctx, req)
	if err != nil {
		return fmt.Errorf("GenerateClientCertificate failed: %w", err)
	}

	fmt.Fprintf(w, "Generated client certificate chain:\n%s\n", strings.Join(resp.GetPemCertificateChain(), "\n"))
	return nil
}

// [END alloydb_v1_alloydbadmin_generate_client_certificate]